package com.codewithmosh.store;

import com.codewithmosh.store.User;

public interface UserRepository {
    void save(User user);
    User findByEmail(String email);
}
