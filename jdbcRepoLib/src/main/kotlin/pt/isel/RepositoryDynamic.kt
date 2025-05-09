package pt.isel

import java.io.File
import java.lang.constant.ClassDesc
import java.net.URLClassLoader
import java.sql.Connection
import kotlin.reflect.KClass
import kotlin.reflect.KType
import java.lang.classfile.ClassBuilder
import java.lang.classfile.ClassFile
import java.lang.classfile.ClassFile.ACC_PUBLIC
import java.lang.classfile.CodeBuilder
import java.lang.classfile.MethodBuilder
import java.lang.constant.ConstantDescs
import java.lang.constant.ConstantDescs.*
import java.lang.constant.MethodTypeDesc
import java.sql.ResultSet
import kotlin.reflect.full.findAnnotation

open class RepositoryDynamic<K : Any, T : Any>(
    connection: Connection,
    domainKlass: KClass<T>
) : RepositoryReflect<K, T>(connection, domainKlass) {

    private val PACKAGE_NAME: String = "pt.isel.dynrepository"
    private val packageFolder = PACKAGE_NAME.replace(".", "/")
    private val root =
        RepositoryReflect::class.java
            .getResource("/")
            ?.toURI()
            ?.path
            ?: "${System.getProperty("user.dir")}/"

    private val rootLoader = URLClassLoader(arrayOf(File(root).toURI().toURL()))

    private val repositories = mutableMapOf<KClass<*>, RepositoryReflect<*, *>>()

    fun <K : Any, T : Any> loadAuxiliaryRepository(
        connection: Connection,
        domainKlass: KClass<*>
    ): RepositoryDynamic<K, T> {  // Agora usa RepositoryDynamic ao invés de RepositoryReflect
        return repositories.getOrPut(domainKlass) {
            buildRepositoryClassfile(domainKlass)
                .constructors
                .first()
                .call(connection) as RepositoryDynamic<*, *>
        } as RepositoryDynamic<K, T>  // Retorna um RepositoryDynamic
    }

    fun <K : Any, T : Any> loadDynamicRepo(
        connection: Connection,
        domainKlass: Class<T>,
    ) = loadDynamicRepo<K, T>(connection, domainKlass.kotlin)

    fun <K : Any, T : Any> loadDynamicRepo(
        connection: Connection,
        domainKlass: KClass<T>,
    ) = repositories.getOrPut(domainKlass) {
        buildRepositoryClassfile(domainKlass)
            .constructors
            .first()
            .call(connection) as RepositoryReflect<*, *>
    } as RepositoryReflect<K, T>

    private fun <T : Any> buildRepositoryClassfile(domainKlass: KClass<T>): KClass<out Any> {
        val className = "RepositoryDyn${domainKlass.simpleName}"
        buildRepositoryByteArray(className, domainKlass)
        return rootLoader
            .loadClass("$PACKAGE_NAME.$className")
            .kotlin
    }

    /**
     * Generates a byte array representing a dynamically created
     * class that extends RepositoryReflect, and then saves it to the
     * corresponding class file.
     */

//----------------------- Comentários Foram Feitos Á Mão (depois tirar) ---------------------

    fun <T : Any> buildRepositoryByteArray(
        className: String,
        domainKlass: KClass<T>,
    ) {
        val internalName = "$PACKAGE_NAME.$className".replace('.', '/')
        val superCD = RepositoryReflect::class.descriptor()
        val repositoryCD = ClassDesc.of("${PACKAGE_NAME}.${className}")
        val entityCD = domainKlass.descriptor()

        val bytes = ClassFile.of().build(repositoryCD) { clb ->
            clb
                .withSuperclass(superCD)
                .withFlags(ClassFile.ACC_PUBLIC)
                .createConstructor(domainKlass)

                // Adiciona o metodo mapRowToEntity
                .withMethod(
                    "mapRowToEntity",
                    MethodTypeDesc.of(entityCD, ResultSet::class.descriptor()),
                    ACC_PUBLIC
                ) { method ->
                    method.withCode { code ->
                        code.new_(entityCD)  // Criar uma nova instância da classe dinâmica
                        code.dup()  // Duplicar para poder passar os parâmetros ao construtor

                        // Instanciar a entidade T com argumentos do ResultSet
                        val constructor = domainKlass.constructors.first()

                        // Para cada parâmetro do construtor
                        constructor.parameters.forEachIndexed { index, param ->
                            val kclass = param.type.classifier as? KClass<*>
                                ?: error("Parameter ${param.name} has no KClass")
                            val CD_RESULT_SET = ClassDesc.of(ResultSet::class.java.name)


                            //code.aload(1) // Carregar `rs` (argumento)
                            //code.sipush(index + 1) // Número da coluna (index + 1)

                            when (kclass) {
                                Long::class -> {
                                    code.aload(1) // rs
                                    code.sipush(index + 1)
                                    code.invokeinterface(
                                        CD_RESULT_SET,
                                        "getLong",
                                        MethodTypeDesc.of(CD_long, CD_int)
                                    )
                                }

                                Int::class -> {
                                    code.aload(1) // rs
                                    code.sipush(index + 1)
                                    code.invokeinterface(
                                        CD_RESULT_SET,
                                        "getInt",
                                        MethodTypeDesc.of(CD_int, CD_int)
                                    )
                                }

                                Boolean::class -> {
                                    code.aload(1) // rs
                                    code.sipush(index + 1)
                                    code.invokeinterface(
                                        CD_RESULT_SET,
                                        "getBoolean",
                                        MethodTypeDesc.of(CD_boolean, CD_int)
                                    )
                                }

                                String::class -> {
                                    code.aload(1) // rs
                                    code.sipush(index + 1)
                                    code.invokeinterface(
                                        CD_RESULT_SET,
                                        "getString",
                                        MethodTypeDesc.of(CD_String, CD_int)
                                    )
                                }

                                java.sql.Date::class -> {
                                    code.aload(1) // rs
                                    code.sipush(index + 1)
                                    code.invokeinterface(
                                        CD_RESULT_SET,
                                        "getDate",
                                        MethodTypeDesc.of(ClassDesc.of("java.sql.Date"), CD_int)
                                    )
                                }
                                // Genérico para qualquer Enum
                                else -> if (kclass.java.isEnum) {
                                    code.aload(1) // rs
                                    code.sipush(index + 1)
                                    // Chama getString para obter a String representando o enum
                                    code.invokeinterface(
                                        CD_RESULT_SET,
                                        "getString",
                                        MethodTypeDesc.of(CD_String, CD_int)
                                    )
                                    // Chama valueOf para transformar a String em um valor do enum
                                    code.invokestatic(
                                        ClassDesc.of(kclass.java.name),
                                        "valueOf",
                                        MethodTypeDesc.of(kclass.descriptor(), CD_String)
                                    )
                                } // Associações com entidades (User, Channel, etc.)
                                else if (kclass.isEntityClass()) {

                                    code.aload(1) // rs
                                    code.sipush(index + 1)
                                    code.invokeinterface(
                                        CD_RESULT_SET,
                                        "getObject",
                                        MethodTypeDesc.of(CD_Object, CD_int)
                                    )

                                    // 2. carregar `this.connection`
                                    code.aload(0) // this
                                    code.getfield( // acessa o campo `connection` da superclasse
                                        ClassDesc.of("pt.isel.RepositoryReflect"),
                                        "connection",
                                        ClassDesc.of("java.sql.Connection")
                                    )


                                    // 4. invokestatic RepositoryDynamicKt.loadDynamicRepo(conn, class)
                                    code.invokestatic(
                                        ClassDesc.of("pt.isel.RepositoryDynamicKt"),
                                        "loadDynamicRepo",
                                        MethodTypeDesc.of(
                                            ClassDesc.of("pt.isel.RepositoryReflect"),
                                            ClassDesc.of("java.sql.Connection")
                                        )
                                    )

                                    // 5. swap → (repo, id)
                                    code.swap()

                                    // 6. repo.getById(id)
                                    code.invokevirtual(
                                        ClassDesc.of("pt.isel.RepositoryReflect"),
                                        "getById",
                                        MethodTypeDesc.of(CD_Object, CD_Object)
                                    )

                                    // 7. cast para tipo correto
                                    code.checkcast(ClassDesc.of(kclass.java.name))
                                } else {
                                    error("Unsupported type in dynamic mapRowToEntity: $kclass")
                                }
                            }
                        }


                        // Construir instância da entidade com os valores lidos
                        val paramDescs = constructor.parameters.map { it.type.descriptor() }.toTypedArray()

                        code.invokespecial(
                            entityCD,
                            "<init>",
                            MethodTypeDesc.of(CD_void, *paramDescs)  // Assinatura do construtor
                        )

                        // Retornar a nova instância criada
                        code.areturn()
                    }
                }
        }

        // Escrever o bytecode no arquivo .class
        val file = File("$root/$packageFolder/$className.class")
        file.parentFile.mkdirs()
        file.writeBytes(bytes)
    }


    fun getRepositoryForType(kclass: KClass<*>): KClass<*> {
        val className = kclass.simpleName
        val repoClassName = "pt.isel.dynrepository.RepositoryDyn$className"

        // Tente carregar dinamicamente a classe do repositório para o tipo
        return try {
            val repoClass = Class.forName(repoClassName).kotlin
            repoClass as KClass<*>
        } catch (e: ClassNotFoundException) {
            error("No repository found for type $className")
        }
    }


    private fun ClassBuilder.createConstructor(domainKlass: KClass<*>): ClassBuilder {
        withMethod(
            INIT_NAME,
            MethodTypeDesc.of(CD_void, Connection::class.descriptor()),
            ACC_PUBLIC
        ) { method: MethodBuilder ->
            method.withCode { code: CodeBuilder ->  //CodeBuilder : ferramenta que nos permite gerar as instruções bytecode que a JVM vai executar.
                //código do contrutor

                code.aload(0)  // Carrega "this", ou seja a instância da classe
                code.aload(1)  // Carrega "conn" (argumento do construtor) para que possamos passá-lo para o construtor da superclasse.
                code.ldc(domainKlass.descriptor())
                code.invokespecial(
                    RepositoryReflect::class.descriptor(),
                    INIT_NAME,
                    MethodTypeDesc.of(CD_void, Connection::class.descriptor(), Class::class.descriptor())
                )  // Chama super(conn), que é o construtor da superClasse

                //superName : nome da superClasse (ex.: pt/isel/RepositoryReflect)
                //<init> : nome do construtor
                //"(Ljava/sql/Connection;)V" : assinatura tipica do metodo (o tipo do parâmetro, neste caso um Connection, recebe um objeto e não retorna nada(void))

                code.return_()  // Termina o metodo
            }
        }
        return this
    }

    /**
     * Returns a ClassDesc of the type descriptor of the given KClass.
     */
    fun KClass<*>.descriptor(): ClassDesc =
        if (this.java.isPrimitive) {
            when (this) {
                Char::class -> CD_char
                Short::class -> CD_short
                Int::class -> CD_int
                Long::class -> CD_long
                Float::class -> CD_float
                Double::class -> CD_double
                Boolean::class -> CD_boolean
                else -> {
                    throw IllegalStateException("No primitive type for ${this.qualifiedName}!")
                }
            }
        } else {
            ClassDesc.of(this.java.name)
        }

    /**
     * Returns a ClassDesc of the type descriptor of the given KType.
     */
    fun KType.descriptor(): ClassDesc {
        val klass = this.classifier as KClass<*>
        return klass.descriptor()
    }

    //verifica a anatoção
    fun KClass<*>.isEntityClass(): Boolean {
        return this.isData && this.annotations.any { it.annotationClass.simpleName == "Table" }
    }
}


