<template>
  <div>
    <h1>MyBlog</h1>
    <router-view></router-view>
    {{$route.path}}
  </div>
</template>