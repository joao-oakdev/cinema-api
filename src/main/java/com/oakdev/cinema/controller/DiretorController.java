package com.oakdev.cinema.controller;

import com.oakdev.cinema.business.DiretorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DiretorController {

    private final DiretorService diretorService;

}
