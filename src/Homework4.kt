class Book {
    var title: String = ""
    var author: String = ""
    var rating: Double = 0.0   // 0..5
}

class Library {
    private val books = mutableListOf<Book>()

    // 1. Add: apply sets up the new book's fields
    fun addBook(title: String, author: String, rating: Double) {
        if (rating !in 0.0..5.0) {
            println("Ошибка: рейтинг должен быть от 0 до 5 (книга «$title» не добавлена)")
            return
        }
        val book = Book().apply {
            this.title = title
            this.author = author
            this.rating = rating
        }
        books.add(book)
        println("Добавлена: «${book.title}», ${book.author}, рейтинг ${book.rating}")
    }

    // 2. Remove: find + let (the block runs only if the book was found)
    fun removeBook(title: String) {
        books.find { it.title.equals(title, ignoreCase = true) }
            ?.let { book ->
                books.remove(book)
                println("Удалена: «${book.title}»")
            } ?: println("Книга «$title» не найдена")
    }

    // 3. Search by title (optional part): filter finds all matches
    fun searchByTitle(query: String): List<Book> =
        books.filter { it.title.contains(query, ignoreCase = true) }

    // 4. Print the catalog: run
    fun printCatalog() = books.run {
        if (isEmpty()) {
            println("Каталог пуст")
        } else {
            println("Каталог (${size} шт.):")
            forEachIndexed { index, book ->
                println("${index + 1}. «${book.title}» — ${book.author}, рейтинг ${book.rating}")
            }
        }
    }

    // 5. Average rating: with
    fun averageRating(): Double = with(books) {
        if (isEmpty()) 0.0 else sumOf { it.rating } / size
    }
}

fun main() {
    val library = Library()

    println("--- Добавление ---")
    library.addBook("Мастер и Маргарита", "М. Булгаков", 4.8)
    library.addBook("Война и мир", "Л. Толстой", 4.5)
    library.addBook("Преступление и наказание", "Ф. Достоевский", 4.7)
    library.addBook("Плохая книга", "Неизвестный", 7.0)   // invalid rating

    println("\n--- Каталог ---")
    library.printCatalog()

    println("\n--- Поиск по названию «война» ---")
    val found = library.searchByTitle("война")
    if (found.isEmpty()) println("Ничего не найдено")
    else found.forEach { println("Найдено: «${it.title}», ${it.author}") }

    println("\n--- Удаление ---")
    library.removeBook("Война и мир")
    library.removeBook("Несуществующая книга")

    println("\n--- Каталог после удаления ---")
    library.printCatalog()

    println("\nСредний рейтинг: ${"%.2f".format(library.averageRating())}")
}