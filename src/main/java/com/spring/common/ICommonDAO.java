package com.spring.common;

import java.util.List;

public interface ICommonDAO<T> {
	public T save(T t);
	public T edit(int id);
	public T update(T t);
	public T delete(T t);
	public List<T> getAll();
}
