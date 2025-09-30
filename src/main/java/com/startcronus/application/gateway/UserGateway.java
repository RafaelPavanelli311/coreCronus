package com.startcronus.application.gateway;

public interface UserGateway {
    // essa parte está quebrada pq eu to sem a codagem do epico User, que possui todos esses metodos :/

    User findById(String userId);

    boolean existsById(String userId);

    User create(User user);

    User update(User user);

    void delete(String userId);
}
