package com.psm.boot.psi.controller;

import com.psm.boot.psi.model.DiagramKindModel;
import com.psm.boot.psi.model.DiagramModel;
import com.psm.boot.psi.service.DiagramService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/psi")
public class DiagramController {
	@Autowired
	private DiagramService diagramService;

	/**
	 * 도면분류
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/diagramkinds")
	public ResponseEntity<List<DiagramKindModel>> getDiagramKinds(@ModelAttribute DiagramCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(diagramService.getDiagramKinds(defaultParam));
	}
	/**
	 * 도면 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/diagrams")
	public ResponseEntity<List<DiagramModel>> getDiagrams(@ModelAttribute DiagramCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(diagramService.getDiagrams(defaultParam));
	}
    @GetMapping(value = "/diagrams/revs")
	public ResponseEntity<List<DiagramModel>> getDiagramRevs(@ModelAttribute DiagramCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(diagramService.getDiagramRevs(defaultParam));
	}
    /**
     * 도면 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/diagram/{psiDiagramId}")
    public ResponseEntity<DiagramModel> getDiagram(@ModelAttribute DiagramCriteria defaultParam, @PathVariable String psiDiagramId) throws Exception {
    	return ResponseEntity.ok().body(diagramService.getDiagram(defaultParam, psiDiagramId));
    }
	/**
	 * 도면 저장
	 * @param DiagramModel
	 * @return
	 */
    @PostMapping(value="/diagram")
	public ResponseEntity<DiagramModel> insertDiagram(@RequestBody DiagramModel model) throws Exception {
    	diagramService.insertDiagram(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 도면 수정
	 * @param DiagramModel
	 * @return
	 */
    @PutMapping(value="/diagram")
	public ResponseEntity<DiagramModel> updateDiagram(@RequestBody DiagramModel model) throws Exception {
    	diagramService.updateDiagram(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 도면 삭제
	 * @param psiDiagramId
	 * @return
	 */
    @DeleteMapping(value="/diagram/{psiDiagramId}")
	public ResponseEntity<Integer> deleteDiagram(@PathVariable String psiDiagramId) throws Exception {
		return ResponseEntity.ok(diagramService.deleteDiagram(psiDiagramId));
	}
}
