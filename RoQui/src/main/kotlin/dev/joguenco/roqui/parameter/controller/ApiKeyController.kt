package dev.joguenco.roqui.parameter.controller

import dev.joguenco.roqui.parameter.dto.ParameterDto
import dev.joguenco.roqui.parameter.service.ParameterService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/roqui/v1")
@PreAuthorize("hasAnyRole('ADMIN')")
class ApiKeyController {
    @Autowired lateinit var parameterService: ParameterService

    @GetMapping("/parameter/api/key")
    fun getApiKey(): ResponseEntity<ParameterDto> {
        val apiKey = parameterService.getApiKey()

        if (apiKey.isEmpty()) return ResponseEntity.noContent().build()

        return ResponseEntity.ok(ParameterDto("X-API-KEY", apiKey))
    }

    @PostMapping("/parameter/api/key")
    fun setApiKey(@RequestBody parameterDto: ParameterDto): ResponseEntity<Any> {
        val apiKey = parameterDto.value

        if (apiKey.isEmpty()) {
            return ResponseEntity.badRequest().body("API key is required")
        }

        val parameter = parameterService.findByName("RoQui HTTP X-API-KEY")
        parameter.value = apiKey
        parameterService.update(parameter)

        return ResponseEntity.ok("Successfully set API key")
    }
}
