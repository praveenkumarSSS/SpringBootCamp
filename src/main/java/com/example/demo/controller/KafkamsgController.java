/*
 * package com.example.demo.controller;
 * 
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.web.bind.annotation.GetMapping; import
 * org.springframework.web.bind.annotation.PathVariable; import
 * org.springframework.web.bind.annotation.RequestMapping; import
 * org.springframework.web.bind.annotation.RestController;
 * 
 * import com.example.demo.service.KafkaProducer;
 * 
 * @RestController
 * 
 * @RequestMapping("/kaka") public class KafkamsgController {
 * 
 * @Autowired KafkaProducer kafkaProducer;
 * 
 * @GetMapping("/send/{message}") public String send(@PathVariable String
 * message) { kafkaProducer.sendMessage(message); return
 * "message sent successfully"; }
 * 
 * }
 */