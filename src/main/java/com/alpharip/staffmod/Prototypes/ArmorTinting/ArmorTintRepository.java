package com.alpharip.staffmod.armortinting;
import java.util.List;
public interface ArmorTintRepository {void save(ArmorTintProfile p);ArmorTintProfile find(String id);boolean remove(String id);List<ArmorTintProfile> findAll();}