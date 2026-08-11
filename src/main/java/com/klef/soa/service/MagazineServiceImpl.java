package com.klef.soa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.entity.Magazine;
import com.klef.soa.repository.MagazineRepository;

@Service
public class MagazineServiceImpl implements MagazineService
{
  @Autowired
  private MagazineRepository repo;

  @Override
  public Magazine addMagazine(Magazine m)
  {
    return repo.save(m);
  }

  @Override
  public Magazine updateMagazine(Magazine m)
  {
    Optional<Magazine> optional = repo.findById(m.getMagazineId());

    if(optional.isPresent())
    {
      Magazine magazine = optional.get();

      magazine.setName(m.getName());
      magazine.setType(m.getType());
      magazine.setStatus(m.getStatus());
      magazine.setLocation(m.getLocation());

      return repo.save(magazine);
    }
    else
    {
      return null;
    }
  }

  @Override
  public List<Magazine> displayAllMagazines()
  {
    return repo.findAll();
  }
  @Override
  public Magazine displayMagazineById(Long id)
  {
    return repo.findById(id).orElse(null);
  }
  @Override
  public String deleteMagazineById(Long id)
  {
    boolean flag = repo.existsById(id);

    if(flag)
    {
      repo.deleteById(id);
      return "Magazine Deleted Successfully";
    }
    else
    {
      return "Magazine ID Not Found";
    }
  }
  @Override
  public List<Magazine> displayMagazineByName(String name)
  {
    return repo.findByName(name);
  }
  @Override
  public List<Magazine> displayMagazineByType(String type)
  {
    return repo.findByType(type);
  }
}