package com.film.filmservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.film.filmservice.entity.query.QueryUser;
import com.film.filmservice.entity.UserInfo;
import com.film.filmservice.handler.EDUException;
import com.film.filmservice.mapper.UserInfoMapper;
import com.film.filmservice.service.UserInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.film.filmservice.vo.RegisterTrendVO;
import javafx.scene.ImageCursor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;
import com.film.common.JwtUtils;
import org.springframework.util.CollectionUtils;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * <p>
 *  服务方法实现类
 * </p>
 *
 * @author 风间
 * @since 2023-07-28
 */
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper,
        UserInfo> implements UserInfoService {

    @Override
    public List<RegisterTrendVO> getRegisterTrend() {
        // 创建返回结果列表
        List<RegisterTrendVO> result = new ArrayList<>();

        // 获取当前时间
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());

        // 生成近三个月的月份列表
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月");

        for (int i = 2; i >= 0; i--) {
            Calendar monthCal = Calendar.getInstance();
            monthCal.setTime(new Date());
            monthCal.add(Calendar.MONTH, -i);

            String monthStr = sdf.format(monthCal.getTime());
            RegisterTrendVO vo = new RegisterTrendVO();
            vo.setMonth(monthStr);
            vo.setCount(0);
            result.add(vo);
        }

        // 计算三个月前的时间
        Calendar threeMonthsAgoCal = Calendar.getInstance();
        threeMonthsAgoCal.setTime(new Date());
        threeMonthsAgoCal.add(Calendar.MONTH, -3);
        Date threeMonthsAgo = threeMonthsAgoCal.getTime();
        Date now = new Date();

        // 查询近三个月的用户数据
        QueryWrapper<UserInfo> wrapper = new QueryWrapper<>();
        wrapper.ge("register_date", threeMonthsAgo)  // 大于等于三个月前
                .le("register_date", now)             // 小于等于现在
                .eq("deleted", 0);                    // 未删除的用户

        List<UserInfo> userList = this.list(wrapper);

        if (CollectionUtils.isEmpty(userList)) {
            return result;
        }

        // 按月份统计注册数量
        Map<String, Integer> monthCountMap = new HashMap<>();
        SimpleDateFormat monthFormat = new SimpleDateFormat("yyyy年MM月");

        for (UserInfo user : userList) {
            Date registerDate = user.getRegisterDate();
            if (registerDate != null) {
                String monthKey = monthFormat.format(registerDate);
                Integer currentCount = monthCountMap.get(monthKey);
                if (currentCount == null) {
                    monthCountMap.put(monthKey, 1);
                } else {
                    monthCountMap.put(monthKey, currentCount + 1);
                }
            }
        }

        // 更新结果
        for (RegisterTrendVO vo : result) {
            String month = vo.getMonth();
            Integer count = monthCountMap.get(month);
            if (count != null) {
                vo.setCount(count);
            }
        }

        return result;
    }

    //条件查询带分页
    @Override
    public void pageListCondtion(Page<UserInfo> page1, QueryUser queryUser) {
//        try {
//            int i = 9/0;
//        }catch (Exception e) {
//            //抛出自定义异常
//            throw new EDUException(20001,"执行了自定义异常EDUException");
//        }
        //关键：quaryUser有传递过来的条件值，判断，如有条件值则拼接条件值
        if(queryUser == null){
            //直接查询分页，不进行条件查询
            baseMapper.selectPage(page1,null);
            return;
        }
        //如果quaryUser不为空
        //从quaryUser对象里面取出条件值
        String username = queryUser.getUsername();
        String nickname = queryUser.getNickname();
        String role = queryUser.getRole();
        String image = queryUser.getImage();
        String poem = queryUser.getPoem();
        String avatar = queryUser.getAvatar();
        String begin_registerDate = queryUser.getBegin_registerDate();
        String end_registerDate = queryUser.getEnd_registerDate();
        //判断条件值是否有值,如果有则拼接条件值
        QueryWrapper<UserInfo> wrapper = new QueryWrapper<>();
        if(username != null && !"".equals(username)){
            //拼接条件
            wrapper.like("username",username);

        }
        if(image != null && !"".equals(image)){
            //拼接条件
            wrapper.like("image",image);

        }
        if(poem != null && !"".equals(poem)){
            //拼接条件
            wrapper.like("poem",poem);

        }
        if(avatar != null && !"".equals(avatar)){
            //拼接条件
            wrapper.like("avatar",avatar);

        }
        if(nickname != null && !"".equals(nickname)){
            //拼接条件
            wrapper.like("nickname",nickname);

        }
        if(role != null && !"".equals(role)){
            //拼接条件
            wrapper.like("role",role);

        }
        if(begin_registerDate != null && !"".equals(begin_registerDate)){
            //拼接条件
            wrapper.ge("register_date",begin_registerDate);

        }
        if(end_registerDate != null && !"".equals(end_registerDate)){
            //拼接条件
            wrapper.le("register_date",end_registerDate);

        }
        //条件查询带分页
        baseMapper.selectPage(page1,wrapper);

    }

    //登录方法
    @Override
    public String frontLogin(UserInfo userInfo) {
        String username = userInfo.getUsername();
        String password = userInfo.getPassword();

        //验证用户名和密码是否为空
        if(username == null || password == null){
            throw new EDUException(20001,"登录失败，用户名和密码为空！");

        }

        //判断用户名是否正确
        QueryWrapper<UserInfo> wrapper = new QueryWrapper<>();
        wrapper.eq("username",username);
        UserInfo usernameInfo = baseMapper.selectOne(wrapper);
        //判断usernameInfo（用户名）是否存在
        if(usernameInfo == null){
            throw new EDUException(20001,"登录失败，用户不存在！");
        }
        //判断密码是否正确
        if(!password.equals(usernameInfo.getPassword())){
            throw new EDUException(20001,"登录失败，密码错误！");
        }
        //判断用户是否被禁用
        if(usernameInfo.getDeleted()==1){
            throw new EDUException(20001,"登录失败，用户被封禁！");
        }

        //登陆成功
        //生成token字符串，使用jwt工具类
        String jwtToken = JwtUtils.getJwtToken(usernameInfo.getId(),usernameInfo.getUsername());
        return jwtToken;
    }

    //前端注册方法
    @Override
    public void register(UserInfo userInfo) {
        //获取注册数据
        String username = userInfo.getUsername();   //用户名
        String password = userInfo.getPassword();   //密码
        String nickname = userInfo.getNickname();    //座右铭
        String email = userInfo.getEmail();     //邮箱
//        String nickname = userInfo.getNickname();   //个人签名
        //验证用户名和密码是否为空    || nickname == null
        if(username == null || password == null || email == null ){
            throw new EDUException(20001,"注册失败，用户名、密码或邮箱为空！");

        }
        //判断用户名是否重复
        QueryWrapper<UserInfo> wrapper = new QueryWrapper<>();
        wrapper.eq("username",username);
        Integer count = baseMapper.selectCount(wrapper);
        if(count > 0) {
            throw new EDUException(20001,"注册失败，该用户已经被注册！");
        }
        //添加注册用户
        UserInfo userObject = new UserInfo();
        userObject.setUsername(username);
        userObject.setPassword(password);
        userObject.setNickname(nickname);
        userObject.setEmail(email);
        userObject.setDeleted(0);
        userObject.setRole(1);
        baseMapper.insert(userObject);

    }
    //查询某一天注册人数
    @Override
    public Integer countRegisterDay(String day) {
        return baseMapper.countRegisterDay(day);
    }
}
