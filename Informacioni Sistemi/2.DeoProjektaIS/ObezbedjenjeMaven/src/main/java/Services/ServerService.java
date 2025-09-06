package Services;

import Entities.Server;

public interface ServerService {
	public void addServer(String naziv,String adresa);
	public void updateServer(int ServerId,String naziv,String adresa);
	public void deleteServer(int ServerId);
	public Server getServer(int Id);
	public Server getServerNaziv(String naziv);
}
