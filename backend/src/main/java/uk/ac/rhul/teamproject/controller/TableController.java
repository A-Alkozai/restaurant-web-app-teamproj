package uk.ac.rhul.teamproject.controller;

import java.util.Arrays;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.teamproject.model.Table;

@RestController
@RequestMapping("/api")
public class TableController {

    @GetMapping("/getTables")
    public ResponseEntity<List<Table>> getTables() {
      return ResponseEntity.ok(
        Arrays.asList(
            new Table(1, 4, 101, true),
            new Table(2, 2, 0, false),
            new Table(3, 6, 102, true)
      ));
    }
}