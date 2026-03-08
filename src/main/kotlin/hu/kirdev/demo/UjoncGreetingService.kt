package hu.kirdev.demo

import org.springframework.stereotype.Service

interface GreetingService {
    fun greetPerson(name: String): String
}

@Service
class UjoncGreetingService : GreetingService {
    override fun greetPerson(name: String): String {
        if (name.lowercase() == "ujonc")
            return "Üdvözöllek a tanfolyamon!"
        else
            return "Szia $name!"
    }
}