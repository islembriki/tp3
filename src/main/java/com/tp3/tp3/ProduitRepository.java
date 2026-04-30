package com.tp3.tp3;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
@Transactional
public class ProduitRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(Produit p) {
        sessionFactory.getCurrentSession().persist(p);
    }

    public List<Produit> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Produit", Produit.class).list();
    }
}