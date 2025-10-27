package userManagememt.service;

import java.util.List;

import userManagememt.entity.User;

public interface UserService  {

	User createUser(User user);

	List<User> getAll();

	User getById(int id);

	User updateById(int id, User user);

	void deleteById(int id);

}
