package com.pucetec.ae1462exam1.services

import com.pucetec.ae1462exam1.dto.BookRequest
import com.pucetec.ae1462exam1.dto.BookResponse
import com.pucetec.ae1462exam1.entities.Book
import com.pucetec.ae1462exam1.repositories.BookRepository
import org.springframework.stereotype.Service

@Service
class BookService(
    private val bookRepository: BookRepository
) {

    fun createBook(request: BookRequest): BookResponse {

        val normalizedTitle = capitalizeWords(request.title.trim())
        val normalizedAuthor = capitalizeWords(request.author.trim())

        val book = Book(
            title = normalizedTitle,
            author = normalizedAuthor,
            priceUsd = request.priceUsd
        )

        val savedBook = bookRepository.save(book)

        return mapToResponse(savedBook)
    }

    fun getAllBooks(): List<BookResponse> {
        return bookRepository.findAll()
            .map { mapToResponse(it) }
            .sortedBy { it.title }
    }

    private fun mapToResponse(book: Book): BookResponse {

        val slug = book.title
            .lowercase()
            .replace(" ", "-")

        val finalPrice = book.priceUsd * 1.12

        return BookResponse(
            id = book.id,
            title = book.title,
            author = book.author,
            slug = slug,
            priceUsd = book.priceUsd,
            finalPrice = finalPrice
        )
    }

    private fun capitalizeWords(text: String): String {
        return text.split(" ")
            .filter { it.isNotBlank() }
            .joinToString(" ") {
                it.lowercase()
                    .replaceFirstChar { c -> c.uppercase() }
            }
    }
}