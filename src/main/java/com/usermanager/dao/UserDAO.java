package com.usermanager.dao;

import com.usermanager.dao.base.BaseDAO;
import com.usermanager.model.AdminModel;
import com.usermanager.model.UserRole;

import java.util.List;
import java.util.Optional;

public interface UserDAO extends BaseDAO<AdminModel, Integer> {

    Optional<AdminModel> findByUsername(String username);
    Optional<AdminModel> findByEmail(String email);
    List<AdminModel> findByRole(UserRole role);
    List<AdminModel> searchByName(String keyword);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    Optional<AdminModel> authenticate(String username, String password);
  //  UserModel getUserById(int id);

}