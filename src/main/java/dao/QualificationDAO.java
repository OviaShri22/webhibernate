package dao;
 
import java.util.List;
import javax.persistence.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import entities.QualificationEntity;
 
public class QualificationDAO {
    Session session = null;
 
    public QualificationDAO() throws Exception {
        this.session = HibernateSession.getSession();
    }
 
    public QualificationEntity findById(String qid) throws Exception {
        Transaction trans = session.beginTransaction();
        QualificationEntity q = session.get(QualificationEntity.class, qid);
        trans.commit();
        return q;
    }
    public List<QualificationEntity> findAllQualifications() throws Exception {
        Transaction trans = session.beginTransaction();
        Query q = session.createQuery("FROM QualificationEntity");
        List<QualificationEntity> result = q.getResultList();
        trans.commit();
        return result;
    }
}