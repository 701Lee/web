import com.yjx.note.dao.NoteDao;
import com.yjx.note.dao.UserDao;
import com.yjx.note.po.Note;
import com.yjx.note.po.User;
import com.yjx.note.service.NoteService;
import com.yjx.note.util.MybatisUtils;
import com.yjx.note.util.Page;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;


public class TestMybatis {
    @Test
    public void test(){
        try(SqlSession sqlSession = MybatisUtils.getSqlSession())
        {
            System.out.println(sqlSession);
        }
    }
    @Test
    public void testQueryUserByName() {
        SqlSession sqlSession = MybatisUtils.getSqlSession();
        UserDao userDao = sqlSession.getMapper(UserDao.class);
        User user = userDao.queryUserByName("李雨");
        System.out.println(user.toString());
    }

    @Test
    public void insertTest(){
        SqlSession sqlSession = MybatisUtils.getSqlSession();
        NoteDao userDao = sqlSession.getMapper(NoteDao.class);
        Note note = new Note();
        note.setTitle("测试标题");
        note.setContent("测试内容");
        note.setTypeId(null);
        int i = userDao.addOrUpdate(note);
        System.out.println(i);
    }

    @Test
    public void test1(){
        try(SqlSession sqlSession = MybatisUtils.getSqlSession()) {
            NoteDao noteDao = sqlSession.getMapper(NoteDao.class);
            List<Note> notes = noteDao.queryNoteLonAndLat(1);
            for (Note note : notes) {
                System.out.println(note);
            }
        }
    }
}