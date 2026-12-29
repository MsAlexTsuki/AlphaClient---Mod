package com.alpharip.staffmod.autotext;

import java.util.*;
public final class AutoTextService {
 private final AutoTextRepository repository;private final AutoTextValidator validator=new AutoTextValidator();
 public AutoTextService(AutoTextRepository r){if(r==null)throw new IllegalArgumentException("repository");repository=r;}
 public synchronized AutoTextResult add(String id,String text,String category,String style,long now){String e=validate(id,text,category,style);if(e!=null)return AutoTextResult.failure(e);if(repository.find(id.trim())!=null)return AutoTextResult.failure("Entry id already exists.");repository.save(new AutoTextEntry(id.trim(),text,category.trim(),style.trim(),now,now));return AutoTextResult.success("Entry added.");}
 public synchronized AutoTextResult update(String id,String text,String category,String style,long now){String e=validate(id,text,category,style);if(e!=null)return AutoTextResult.failure(e);AutoTextEntry old=repository.find(id.trim());if(old==null)return AutoTextResult.failure("Entry not found.");repository.save(new AutoTextEntry(old.getId(),text,category.trim(),style.trim(),old.getCreatedAt(),now));return AutoTextResult.success("Entry updated.");}
 public synchronized AutoTextResult remove(String id){if(validator.validateId(id)!=null)return AutoTextResult.failure("Entry id is required.");return repository.remove(id.trim())?AutoTextResult.success("Entry removed."):AutoTextResult.failure("Entry not found.");}
 public AutoTextEntry find(String id){return repository.find(id);}public List<AutoTextEntry> list(){return repository.list();}
 public AutoTextSnapshot snapshot(){return new AutoTextSnapshot(repository.list());}
 private String validate(String id,String text,String category,String style){String e=validator.validateId(id);if(e==null)e=validator.validateText(text);if(e==null)e=validator.validateLabel(category,"Category");if(e==null)e=validator.validateLabel(style,"Style");return e;}
}