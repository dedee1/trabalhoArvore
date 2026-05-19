# Remoção em Árvore Binária de Busca

## Objetivo

O objetivo deste trabalho foi implementar a funcionalidade de remoção de qualquer nó em uma Árvore Binária de Busca, utilizando como base o projeto disponibilizado pelo professor.

O projeto original já possuía uma classe `No`, responsável por armazenar o conteúdo do nó e suas referências para esquerda e direita, além de uma classe `ArvoreBinaria`, responsável por inserir elementos e realizar os percursos pré-ordem, em-ordem e pós-ordem.

A nova implementação adiciona a funcionalidade de remoção, tratando os três casos exigidos:

- remoção de nó folha;
- remoção de nó com um filho;
- remoção de nó com dois filhos.

Para o caso de remoção de nó com dois filhos, foi utilizada a estratégia do sucessor, também chamada de "menor dos maiores".

## Funcionamento da remoção

A remoção foi implementada respeitando a propriedade principal de uma Árvore Binária de Busca: valores menores que o nó atual ficam na subárvore esquerda, enquanto valores maiores ficam na subárvore direita.

O método `remover` recebe o valor que deve ser excluído da árvore. Antes da remoção, o código verifica se a árvore está vazia e também se o valor realmente existe na árvore. Essa verificação evita tentar remover valores inexistentes.

A remoção em si é feita pelo método `removerRecursivo`, que percorre a árvore comparando o valor procurado com o conteúdo do nó atual.

Se o valor for menor que o conteúdo do nó atual, a busca continua pela esquerda. Se for maior, continua pela direita. Quando o valor é encontrado, a remoção é feita de acordo com a quantidade de filhos do nó.

## Remoção de nó folha

O primeiro caso tratado é o nó folha. Um nó folha é um nó que não possui filho esquerdo nem filho direito.

Nesse caso, a remoção é simples: o método retorna `null`. Assim, o nó pai deixa de apontar para o nó removido.

No código, esse caso é representado por:

```java
if (atual.getEsquerda() == null && atual.getDireita() == null) {
    return null;
}