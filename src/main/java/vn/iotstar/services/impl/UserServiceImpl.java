package vn.iotstar.services.impl;

import java.util.Date;

import vn.iotstar.daos.UserDao;
import vn.iotstar.daos.impl.UserDaoImpl;
import vn.iotstar.models.User;
import vn.iotstar.services.UserService;

public class UserServiceImpl implements UserService {
    private UserDao dao = new UserDaoImpl();

    @Override
    public boolean register(String username, String password, String email, String fullname, String phone) {
        if (dao.checkExistUsername(username) || dao.checkExistEmail(email) || dao.checkExistPhone(phone)) {
            return false;
        }
        Date now = new Date();
        User u = new User(email, username, fullname, password, null, 2, phone, now);
        dao.insert(u);
        return true;
    }

    @Override
    public boolean checkExistEmail(String email) {
        return dao.checkExistEmail(email);
    }

    @Override
    public boolean checkExistUsername(String username) {
        return dao.checkExistUsername(username);
    }

    @Override
    public User login(String username, String password) {
        User u = dao.findByUsername(username);
        if (u != null && u.getPassWord().equals(password)) {
            return u;
        }
        return null;
    }
}
