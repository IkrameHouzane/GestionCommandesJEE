package ma.fstt.service;

import java.util.List;

    public interface IDao<T> {

        void create(T entity) throws Exception;   //insertion dans la table

        void update(T entity) throws Exception;

        void delete(Long id) throws Exception;

        T findById(Long id) throws Exception;  //lecture des données

        List<T> findAll() throws Exception;     //lecture des données
    }


