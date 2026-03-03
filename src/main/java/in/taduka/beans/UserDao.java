package in.taduka.beans;

import org.springframework.stereotype.Repository;

@Repository
public class UserDao {
   public UserDao() {
	   System.out.println("UerDao :: constructor");
   }
}
