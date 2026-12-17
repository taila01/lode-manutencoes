<script setup>
import { onBeforeUnmount, onMounted, ref } from 'vue'

const dialogo = ref(null)

onMounted(() => dialogo.value.showModal())
onBeforeUnmount(() => dialogo.value.close())

const props = defineProps({
  equipamento: Object,
  salvando: Boolean,
  erro: String,
})

const emit = defineEmits(['fechar', 'salvar'])

const formulario = ref({
  nome: props.equipamento?.nome || '',
  tipo: props.equipamento?.tipo || '',
  dataInstalacao: props.equipamento?.dataInstalacao || '',
  status: props.equipamento?.status || 'OPERACIONAL',
})

const erroValidacao = ref('')

function salvar() {
  if (props.salvando) return

  const { nome, tipo } = formulario.value
  if (!nome.trim() || !tipo.trim()) {
    erroValidacao.value = !nome.trim() ? 'Informe o nome do equipamento.' : 'Informe o tipo do equipamento.'
    return
  }

  erroValidacao.value = ''
  emit('salvar', { ...formulario.value })
}
</script>

<template>
  <dialog
    ref="dialogo"
    class="modal"
    aria-labelledby="titulo-salvando"
    @cancel.prevent="!salvando && emit('fechar')"
  >
    <div class="modal-header">
      <h3 id="titulo-salvando">
        {{ equipamento ? 'Editar equipamento' : 'Novo equipamento' }}
      </h3>

      <button
        class="close-button"
        aria-label="Fechar"
        :disabled="salvando"
        @click="emit('fechar')"
      >
        &times;
      </button>
    </div>

    <form @submit.prevent="salvar">
      <div class="modal-body">
        <div>
          <label for="nome">Nome</label>
          <input
            :disabled="salvando"
            id="nome"
            autofocus
            v-model.trim="formulario.nome"
            maxlength="100"
            required
          />
        </div>

        <div>
          <label for="tipo">Tipo</label>
          <input
            :disabled="salvando"
            id="tipo"
            v-model.trim="formulario.tipo"
            maxlength="50"
            required
          />
        </div>

        <div>
          <label for="dataInstalacao">Data de instalação</label>
          <input
            :disabled="salvando"
            id="dataInstalacao"
            v-model="formulario.dataInstalacao"
            type="date"
            required
          />
        </div>

        <div>
          <label for="statusEquipamento">Status</label>
          <select
            :disabled="salvando"
            id="statusEquipamento"
            v-model="formulario.status"
            required
          >
            <option value="OPERACIONAL">Operacional</option>

            <option value="MANUTENCAO_NECESSARIA">
              Manutenção necessária
            </option>

            <option value="CRITICO">Crítico</option>
          </select>
        </div>

        <p v-if="erroValidacao || erro" class="error-message" role="alert">
          {{ erroValidacao || erro }}
        </p>
      </div>

      <div class="modal-footer">
        <button
          type="button"
          class="btn"
          :disabled="salvando"
          @click="emit('fechar')"
        >
          Cancelar
        </button>

        <button
          type="submit"
          class="btn btn-primary"
          :disabled="salvando"
        >
          {{ salvando ? 'Salvando...' : 'Salvar' }}
        </button>
      </div>
    </form>
  </dialog>
</template>
