package hu.kirdev.demo

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class MainController(val greetingService: GreetingService) {

    @GetMapping("/greet/{name}")
    fun greet(@PathVariable name: String) : String {
        return greetingService.greetPerson(name)
    }

    @GetMapping("/greetings")
    fun getGreetCount(@RequestParam name: String): String {
        return "$name ${greetingService.getGreetingCount(name)} alkalommal lett köszöntve"
    }
}