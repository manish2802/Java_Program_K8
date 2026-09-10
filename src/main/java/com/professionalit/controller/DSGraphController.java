package com.professionalit.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.professionalit.dto.EdgeRequest;

@RestController
@RequestMapping("/api/graph")
public class DSGraphController {

	@PostMapping("/edge")
	public String addEdge(@RequestBody EdgeRequest request) {

		return "Edge added successfully";
	}

	@GetMapping
	public Map<Integer, List<Integer>> getGraph() {
		return null;

	}

	@GetMapping("/bfs/{start}")
	public List<Integer> bfs(@PathVariable int start) {
		return null;

	}

	@GetMapping("/dfs/{start}")
	public List<Integer> dfs(@PathVariable int start) {
		return null;
	}
}
