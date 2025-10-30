package com.example.repo;

import com.example.model.Envio;

import java.util.*; 
import java.util.concurrent.ConcurrentHashMap;

public class EnvioRepo {
  private final Map<String, Envio> data = new ConcurrentHashMap<>();

  public List<Envio> all(){ 
    return new ArrayList<>(data.values()); 
  }

  public Envio get(String id){ 
    return data.get(id); 
  }

  public Envio add(Envio e){ 
    data.put(e.id, e); 
    return e; 
  }

  public void addAll(List<Envio> list){ 
    list.forEach(this::add); 
  }
}
