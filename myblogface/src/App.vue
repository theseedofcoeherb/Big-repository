<template>
  <div class="app-shell">
    <nav class="nav-bar">
      <router-link to="/list">文章列表</router-link>
      <router-link to="/create">新建文章</router-link>
    </nav>

    <main class="page-content">
      <router-view />
    </main>
  </div>
</template>

<style>
.app-shell {
  max-width: 900px;
  margin: 0 auto;
  padding: 1rem;
}
.nav-bar {
  margin-bottom:20px;
  display:flex;
  gap:20px;
}
.nav-bar a {
  text-decoration:none;
  font-size:18px;
}
</style>