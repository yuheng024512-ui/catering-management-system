<template>
  <div class="dish-card" @click="handleClick">
    <div class="card-image">
      <el-image v-if="dish.dishImage" :src="dish.dishImage" fit="cover" style="width:100%;height:100%;">
        <template #error>
          <div class="placeholder-image"><el-icon size="48"><Picture /></el-icon></div>
        </template>
      </el-image>
      <div v-else class="placeholder-image"><el-icon size="48"><Picture /></el-icon></div>
    </div>
    <div class="card-info">
      <h3 class="dish-name">{{ dish.dishName }}</h3>
      <div class="dish-price">
        <span class="price">{{ dish.price?.toFixed(2) }}</span>
        <span class="unit">RMB</span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'

const props = defineProps({
  dish: { type: Object, required: true }
})

const router = useRouter()
const handleClick = () => { router.push(`/portal/dishes/${props.dish.id}`) }
</script>

<style scoped>
.dish-card { background: #fff; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 12px rgba(0,0,0,0.1); cursor: pointer; transition: all 0.3s; }
.dish-card:hover { transform: translateY(-4px); box-shadow: 0 4px 16px rgba(0,0,0,0.15); }
.card-image { width: 100%; aspect-ratio: 4/3; overflow: hidden; }
.placeholder-image { width: 100%; height: 100%; background: #f0f0f0; display: flex; align-items: center; justify-content: center; color: #ccc; }
.card-info { padding: 12px; }
.dish-name { font-size: 14px; color: #333; margin: 0 0 8px 0; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.dish-price { display: flex; align-items: baseline; gap: 4px; }
.price { font-size: 18px; font-weight: bold; color: #ff4757; }
.unit { font-size: 12px; color: #999; }
</style>
