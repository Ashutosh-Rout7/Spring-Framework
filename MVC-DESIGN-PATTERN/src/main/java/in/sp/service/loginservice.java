package in.sp.service;

import in.sp.beans.User;
import in.sp.dao.logindao;

// SERVICE CLASS
public class loginservice 
{
    public User loginservices(String email, String pass)
    {
        logindao dao = new logindao();
        return dao.logindaoo(email, pass);
    }
}
