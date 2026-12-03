package com.moviecatalog.ai_agent.tool;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

//@Service
//@Slf4j
//public class DateTimeTools implements AgentTool {
//
//    @Tool(description = "Get the current date and time")
//    public String getCurrentTime() {
//        log.info("Calling tool {}", "getCurrentTime");
//        return LocalDateTime.now().toString();
//    }
//
//    @Tool(description = "Add two numbers together. " +
//            "Use this tool whenever the user asks to add numbers or calculate their sum. " +
//            "Do not use multiply for addition.")
//    public int calculateSum(int a, int b) {
//        log.info("Calling calculateSum: a={}, b={}", a, b);
//        return a + b;
//    }
//
//    @Tool(description = "Multiply two numbers. " +
//            "Use this tool only when the user asks for multiplication.")
//    public int multiply(int a, int b) {
//        log.info("Calling multiply: a={}, b={}", a, b);
//        return a * b;
//    }
//
//    @Tool(description = "Subtract the second number from the first")
//    public int subtract(int a, int b) {
//        log.info("Calling subtract: a={}, b={}", a, b);
//        return a - b;
//    }
//}
