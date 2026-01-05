package br.com.willboss.willboss.resources;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/test")
public class Resources {

	@GetMapping(value = "/message/{textUser}")
	public ResponseEntity<String> message(@PathVariable String textUser) {
		return ResponseEntity.ok().body(textUser);
	}
	
	@GetMapping(value = "/boss")
	public ResponseEntity<String> boss() {
		return ResponseEntity.ok().body("Will é BOSS");
	}
	
	@DeleteMapping(value = "/delete")
	public ResponseEntity<String> delete() {
		return ResponseEntity.ok().body("Tem nada para deletar, nem banco de dados tem!");
	}
	
	@PostMapping(value = "/insert")
	public ResponseEntity<String> insert() {
		return ResponseEntity.ok().body("Tem nada para inserir, nem banco de dados tem!");
	}
}
