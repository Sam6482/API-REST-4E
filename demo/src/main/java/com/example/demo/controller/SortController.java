package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.RequestCadena;
import com.example.demo.service.SortService;

@RestController//Configuracion de controlador (por tag)
@RequestMapping("/api/sort")
public class SortController {
      
       @Autowired
       SortService service;

    @PostMapping("/burbuja")
    public int[] bubbleSort(@RequestBody RequestCadena request){

        String[] partes= request.getCadena().split(",");//Recibimos el String y lo convertimos en un arreglo de String
        int [] numeros = new int[partes.length]; // Declaracion de el arreglo de numeros
        for (int i = 0; i < partes.length; i++) { // Cada numero recibido se convierte en un numero entero
            
            numeros[i] = Integer.parseInt(partes[i]); //Los guarda en la posicion que estaban los numeros
        }
        return service.sort(numeros);
    }

    @PostMapping("/selection")
    public int[] SelectionSort(@RequestBody RequestCadena request){

        String[] partes= request.getCadena().split(",");//Recibimos el String y lo convertimos en un arreglo de String
        int [] numeros = new int[partes.length]; // Declaracion de el arreglo de numeros
        for (int i = 0; i < partes.length; i++) { // Cada numero recibido se convierte en un numero entero

            numeros[i] = Integer.parseInt(partes[i]); //Los guarda en la posicion que estaban los numeros
        }
        return service.selectionSort(numeros);
    }

    @PostMapping("/insertion")
    public int[] insertionSort(@RequestBody RequestCadena request){

        String[] partes= request.getCadena().split(",");//Recibimos el String y lo convertimos en un arreglo de String
        int [] numeros = new int[partes.length]; // Declaracion de el arreglo de numeros
        for (int i = 0; i < partes.length; i++) { // Cada numero recibido se convierte en un numero entero

            numeros[i] = Integer.parseInt(partes[i]); //Los guarda en la posicion que estaban los numeros
        }
        return service.insertionSort(numeros);
    }

}
