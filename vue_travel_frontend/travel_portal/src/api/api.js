import request, {post, get} from "@/utils/request";
// 登陆
export const login = (params) => post("/login", params)
//登出
export const logout = () => get("/login/logout")
//获取登陆用户信息
export const getUser = () => get("/user/getUserInfo")
//修改个人信息
export const setUserInfo = (params) => post("/user/setUserInfo", params)
//修改个人头像
export const setUserAvatar = (params) => get("/user/setUserAvatar", params)