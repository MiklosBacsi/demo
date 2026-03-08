package hu.kirdev.demo

import org.springframework.stereotype.Service

interface GreetingService {
    fun greetPerson(name: String): String
    fun getGreetingCount(name: String): Long
}

@Service
class UjoncGreetingService(val greetingRepository: GreetingRepository) : GreetingService {

    override fun greetPerson(name: String): String {
        greetingRepository.save(GreetingEntity(name = name))

        if (name.lowercase() == "ujonc")
            return "Üdvözöllek a tanfolyamon!"
        else
            return "Szia $name!"
    }

    override fun getGreetingCount(name: String) : Long {
        return greetingRepository.countByNameIgnoreCase(name)
    }
}