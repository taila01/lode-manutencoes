<script setup>
import { onBeforeUnmount, onMounted, ref } from 'vue'

const dialogo = ref(null)

onMounted(() => dialogo.value.showModal())
onBeforeUnmount(() => dialogo.value.close())
defineProps({
  equipamento: {
    type: Object,
    required: true,
  },
  excluindo: Boolean,
  erro: String,
})

const emit = defineEmits(['fechar', 'confirmar'])
</script>

<template>
  <dialog
    ref="dialogo"
    class="modal"
    aria-labelledby="titulo-excluindo"
    @cancel.prevent="!excluindo && emit('fechar')"
  >
    <div class="modal-header">
      <h3 id="titulo-excluindo">Excluir equipamento</h3>

      <button
        class="close-button"
        :disabled="excluindo"
        aria-label="Fechar"
        @click="emit('fechar')"
      >
        &times;
      </button>
    </div>

    <div class="modal-body">
      <p>
        Deseja realmente excluir o equipamento
        <strong>{{ equipamento.nome }}</strong>?
      </p>

      <p>Esta ação não poderá ser desfeita.</p>

      <p v-if="erro" class="error-message" role="alert">
        {{ erro }}
      </p>
    </div>

    <div class="modal-footer">
      <button
        autofocus
        class="btn"
        :disabled="excluindo"
        @click="emit('fechar')"
      >
        Cancelar
      </button>

      <button
        class="btn btn-danger"
        :disabled="excluindo"
        @click="emit('confirmar')"
      >
        {{ excluindo ? 'Excluindo...' : 'Excluir' }}
      </button>
    </div>
  </dialog>
</template>
