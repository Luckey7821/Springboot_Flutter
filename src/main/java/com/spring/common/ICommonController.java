package com.spring.common;

import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;


public interface ICommonController<T> {
	public T save(T t);
	public ResponseEntity<T> edit(int id);
	public ResponseEntity<T> update(int id, T t);
	public Map<String, Boolean> delete(int id);
	public List<T> getAll();
}
