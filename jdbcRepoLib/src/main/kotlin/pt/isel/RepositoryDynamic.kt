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
import java.lang.constant.ConstantDescs.*
import java.lang.constant.MethodTypeDesc


private const val PACKAGE_NAME: String = "pt.isel.dynrepository"
private val packageFolder = PACKAGE_NAME.replace(".", "/")

private val root =
    RepositoryReflect::class.java
        .getResource("/")
        ?.toURI()
        ?.path
        ?: "${System.getProperty("user.dir")}/"

private val rootLoader = URLClassLoader(arrayOf(File(root).toURI().toURL()))

private val repositories = mutableMapOf<KClass<*>, RepositoryReflect<*, *>>()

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
    val internalName = "$PACKAGE_NAME.$className".replace('.', '/')//ex.: pt.isel.RepositoryDynUser -> pt/isel/RepositoryDynUser(formato JVM)

    val superCD = RepositoryReflect::class.descriptor()

    // Criação da classe dinâmica/pública chamada RepositoryDynX que extende RepositoryReflect
    val repositoryCD = ClassDesc.of("${PACKAGE_NAME}.${className}")
    val bytes =
        ClassFile.of().build(repositoryCD) { clb ->
            clb
                .withSuperclass(superCD)    // Extende RepositoryReflect
                .withFlags(ClassFile.ACC_PUBLIC)  // Define a classe como pública
                .createConstructor(domainKlass)
                // Adiciona o construtor à classe

        }

    // Escreve o bytecode no ficheiro .class

    val file = File("$root/$packageFolder/$className.class")
    file.parentFile.mkdirs()  // Cria os diretórios caso não existam
    file.writeBytes(bytes)  // Escreve o bytecode no ficheiro
}


private fun ClassBuilder.createConstructor(domainKlass: KClass<*>): ClassBuilder {
    withMethod(INIT_NAME, MethodTypeDesc.of(CD_void, Connection::class.descriptor()), ACC_PUBLIC) { method: MethodBuilder -> // fazer uma fun auxiliar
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

