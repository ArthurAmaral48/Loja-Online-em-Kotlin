data class Produto(
    val nome: String,
    var quantidade: Int,
    var valor: Double,
    var comprado: Boolean = false
) {
    fun subtotal(): Double {
        return quantidade * valor
    }

    fun status(): String {
        return if (comprado) "[OK]" else "[ ]"
    }
}

fun adicionarItem(lista: MutableList<Produto>) {
    print("Nome do produto: ")
    val nome = readlnOrNull()?.uppercase()?.trim() ?: return

    if (lista.any { it.nome == nome }) {
        println("Item já está na lista!")
    } else {
        print("Quantidade: ")
        val qtd = readlnOrNull()?.toIntOrNull() ?: 1

        print("Valor unitário: ")
        val valor = readlnOrNull()?.toDoubleOrNull() ?: 0.0

        val produto = Produto(nome, qtd, valor)
        lista.add(produto)

        println("Adicionado!")
    }
}

fun removerItem(lista: MutableList<Produto>) {
    print("Nome para remover: ")
    val nome = readlnOrNull()?.uppercase()?.trim() ?: return

    if (lista.removeIf { it.nome == nome }) {
        println("Removido!")
    } else {
        println("Não encontrado.")
    }
}

fun marcarComprado(lista: MutableList<Produto>) {
    print("Nome do item comprado: ")
    val nome = readlnOrNull()?.uppercase()?.trim() ?: return

    val item = lista.find { it.nome == nome }

    if (item != null) {
        item.comprado = true
        println("Marcado como comprado")
    } else {
        println("Não encontrado.")
    }
}

fun verLista(lista: MutableList<Produto>) {
    if (lista.isEmpty()) {
        println("Sua lista está vazia.")
        return
    }

    var totalGeral = 0.0

    println("\nITENS NA LISTA")
    for (p in lista) {
        val subtotal = p.subtotal()
        totalGeral += subtotal

        println("${p.status()} ${p.nome} | Qtd: ${p.quantidade} | Un: R$${p.valor} | Sub: R$$subtotal")
    }


    println("TOTAL: R$%.2f".format(totalGeral))
}

fun main() {
    val listaCompras = mutableListOf<Produto>()

    while (true) {
        println("\nLISTA DE COMPRAS")
        println("1. Adicionar Item")
        println("2. Remover Item")
        println("3. Marcar como Comprado")
        println("4. Ver Lista")
        println("5. Sair")
        print("Escolha uma opção: ")

        when (readlnOrNull()) {
            "1" -> adicionarItem(listaCompras)
            "2" -> removerItem(listaCompras)
            "3" -> marcarComprado(listaCompras)
            "4" -> verLista(listaCompras)
            "5" -> break
            else -> println("Opção inválida")
        }
    }
}