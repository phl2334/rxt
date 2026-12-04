import newAxios from '../util/index'

// 加入购物车
function add(data) {
    return newAxios.post('/cart/add', data)
}

// 查询某人购物车
function list(ownName) {
    return newAxios.get(`/cart/list/${ownName}`)
}

// 修改数量
function update(data) {
    return newAxios.put('/cart/update', data)
}

// 删除一条
function remove(shoppingId) {
    return newAxios.delete(`/cart/${shoppingId}`)
}

let cartservice =
    { add, list, update, remove }
export default cartservice
