package org.zeta.pecms.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.zeta.pecms.constants.RequestMappingConstants;
import org.zeta.pecms.dto.request.PecEmailRequestDto;
import org.zeta.pecms.dto.response.PecEmailResponseDto;
import org.zeta.pecms.enumerations.PecEmailStatus;

import java.util.List;


@RequestMapping(RequestMappingConstants.REQUEST_MAPPING_PEC_EMAIL)
public interface PecEmailController {

    @GetMapping
    public ResponseEntity<Page<PecEmailResponseDto>> get(
            @RequestParam(required = false) List<String> from,
            @RequestParam(required = false) List<String> to,
            @RequestParam(required = false) String body,
            @RequestParam(required = false) String subject,
            @RequestParam(required = false) PecEmailStatus status,
            Pageable pageable
    );

    @PostMapping
    public ResponseEntity<PecEmailResponseDto> post(@RequestBody PecEmailRequestDto pecEmailRequestDto);
}
