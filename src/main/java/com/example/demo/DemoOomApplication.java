package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;


@SpringBootApplication
public class DemoOomApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoOomApplication.class, args);
	}

}


@RestController
class OomController {

	// A static list to hold references to objects, preventing garbage collection
	private static final List<byte[]> memoryLeakList = new ArrayList<>();
	private int ctr=0;

	@GetMapping("/simulate-oom")
	public String simulateOom() {
		while (true) {
			// Allocate 1 megabyte of memory in each iteration
			// This will quickly consume all available heap space
			memoryLeakList.add(new byte[1024 * 1024]);
			// In a real application, a large data processing loop or static
			// map/list with unremoved entries causes this issue.
		    ctr=ctr+1;
		    System.out.println("count="+ctr);

		}

	}
}

