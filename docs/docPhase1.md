## 1.2.
### Micro-benchmarking:


<p align="center">
    <img src="./benchmark.png" alt="Fig1" width="600" />
</p>
<p align="center">
  <em>Figura 1- Benchmark</em>
</p>

Em relação aos resultados obtido na tabela acima, podemos averiguar que a versão ad-hoc (ChannelRepositoryJdbc) teve uma média de execução ~767.968ns/op. Já a versão com reflexão (RepositoryReflect) foi significativamente mais lenta, com média ~18824.342ns/op.

Já no caso do erro experimental, a margem de erro na versão com reflexão é relativamente alta (924.211ns/op), indicando maior variabilidade na medição, possivelmente por fatores como alocação dinâmica de objetos e introspecção via reflexão. A versão ad-hoc teve um erro muito menor, indicando execuções mais consistentes.

Concluímos que a benchmark demonstra claramente que o uso de reflexão (RepositoryReflect) demonstra um maior desempenho em comparação com a implementação ad-hoc direta. Embora a reflexão traga vantagens como maior flexibilidade e menor duplicação de código, esta não é indicada em caminhos críticos de desempenho, especialmente em aplicações que fazem uso intensivo de acessos a dados.

## 1.3.
### New domain model
<p align="center">
    <img src="./model.png" alt="Fig1" width="600" />
</p>
<p align="center">
  <em>Figura 2- ballet model </em>
</p>

Para o ponto 1.3, optámos por implementar um novo modelo de domínio dedicado a tudo o que envolve o ballet. Foram então criadas três entidades: a escola de ballet (balletSchool), os dançarinos (Dancer) e, por fim, os espetáculos (Show).

Estabelecemos apenas relações do tipo 1:N. Um exemplo é a relação entre Dancer e balletSchool, em que o dançarino é uma entidade dependente da escola. Isto porque vários dançarinos podem frequentar uma e apenas uma escola, enquanto uma escola pode ter vários dançarinos associados. A outra relação 1:N ocorre entre Show e balletSchool, sendo o espetáculo também dependente da escola. Ou seja, cada espetáculo está associado a uma única escola, embora uma escola possa estar envolvida em múltiplos espetáculos.

Adicionalmente, foram criados testes com o objetivo de validar o correto funcionamento do modelo implementado.

É ainda importante referir que a criação das tabelas e a inserção de dados foram realizadas em ficheiros separados, nomeadamente ballet-db-ddl.sql e ballet-db-dml.sql. Para garantir a execução destes scripts, foi necessário atualizar o ficheiro Dockerfile-chat-db, adicionando as instruções correspondentes à inclusão dos novos scripts.