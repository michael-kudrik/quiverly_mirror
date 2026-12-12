<script setup lang="ts">
import { useAuthStore } from "~/stores/auth";

const authStore = useAuthStore();
</script>

<template>
    <div
        class="flex flex-col md:flex-row items-start md:items-center justify-between gap-12 min-h-[calc(90vh-8rem)] max-w-6xl mx-auto px-6 py-10 md:px-12"
    >
        <div class="space-y-3">
            <h1 class="text-5xl font-bold">
                Welcome{{ authStore.username ? ` ${authStore.username}` : "" }}
            </h1>
            <p class="text-3xl">Did you have a good surf?</p>
            <div class="flex flex-wrap gap-3 pt-4">
                <NuxtLink to="/sessions" data-cuelume-toggle class="btn btn-primary btn-lg">
                    Log Session
                </NuxtLink>
                <NuxtLink to="/quiver" data-cuelume-toggle class="btn btn-ghost btn-lg">
                   Quiver
                </NuxtLink>
            </div>
        </div>

        <div class="flex justify-center md:justify-end w-full md:w-auto">
            <SurferIcon class="h-56 md:h-72 lg:h-80 w-auto shrink-0" />
        </div>
    </div>
</template>
