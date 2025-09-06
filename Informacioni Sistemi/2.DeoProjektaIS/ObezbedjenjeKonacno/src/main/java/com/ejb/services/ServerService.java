package com.ejb.services;

import java.util.List;

import com.jpa.*;

public interface ServerService {
	public void addServer(String naziv,String adresa);
	public void updateServer(int ServerId,String naziv,String adresa);
	public void deleteServer(int ServerId);
	public Server getServer(int Id);
	public List<Server> getServeri();
	public Server getServerNaziv(String naziv);
}
