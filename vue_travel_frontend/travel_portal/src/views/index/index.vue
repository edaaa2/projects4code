<template>
  <div class="index">
    <headers></headers>
    <el-carousel height="500px">
      <el-carousel-item v-for="(item,index) in rotations" :key="index">
        <img style="width:100%;height:100%" :src="$store.state.HOST + item.image">
      </el-carousel-item>
    </el-carousel>
    <div class="index1">
      <div class="index2">
        <div class="index3">
          推荐景点
        </div>
        <div class="index4">
          <div class="index5" v-for="(item,index) in attractions" :key="index">
            <img style="width:100%;height:220px" :src="item.images.split(',')[0]">
            <div class="index6">
              <div class="index7">{{ item.name }}</div>
              <div class="index8">{{ item.introduce }}</div>
            </div>
            <div class="index9" style="margin-top:10px" @click="toInfo(item.id)">
              预 约
            </div>
          </div>
        </div>
        <el-button style="margin-top:10px" size="small" type="primary" plain @click="toAttraction">查看更多</el-button>
      </div>
    </div>
    <div class="index10">
    </div>
    <div class="index11">
      全年总接待游客量：{{ count }}
    </div>
    <div class="index1">
      <div class="index2">
        <div class="index3">
          旅游路线
        </div>
        <div class="index4">
          <div class="index5" v-for="(item,index) in line" :key="index">
            <img style="width:100%;height:220px" :src="item.images.split(',')[0]">
            <div class="index6">
              <div class="index7">{{ item.name }}</div>
              <div class="index8">{{ item.introduce }}</div>
              <div class="index9" @click="toLineInfo(item.id)">
                查 看
              </div>
            </div>
          </div>
        </div>
        <el-button style="margin-top:10px" size="small" type="primary" plain @click="toLine">查看更多</el-button>
      </div>
    </div>
    <bottoms></bottoms>
  </div>
</template>

<script>
import {getSysRotationsList, getSysAttractionsIndex, getUserCount, getSysLineIndex} from '@/api/api'
import headers from '@/components/header'
import bottoms from '@/components/bottom'

export default {
  data() {
    return {
      rotations: [],
      attractions: [],
      count: 0,
      line: [],
    }
  },
  components: {
    headers,
    bottoms
  },
  methods: {
    toAttraction() {
      
    },
    toLine() {
      
    },
    toInfo(id) {
      
    },
    toLineInfo(id) {
      
    },
    getSysRotationsList() {

    },
    getSysAttractionsIndex() {

    },
    getUserCount() {

    },
    getSysLineIndex() {

    }
  },
  created() {

  },
  mounted() {
    this.getSysRotationsList()
    this.getSysAttractionsIndex()
    this.getUserCount()
    this.getSysLineIndex()
  }
}
</script>

<style scoped>
@import url('../../assets/css/index.css');
</style>