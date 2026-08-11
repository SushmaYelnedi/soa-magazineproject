package com.klef.soa.service;

import java.util.List;

import com.klef.soa.entity.Magazine;

public interface MagazineService
{
  Magazine addMagazine (Magazine m);
  Magazine updateMagazine (Magazine m);
  List<Magazine> displayAllMagazines();
  Magazine displayMagazineById(Long id);
  String deleteMagazineById(Long id);
  List<Magazine> displayMagazineByName(String name);
  List<Magazine> displayMagazineByType(String type);
}