<script setup>
import { ref, onMounted, computed } from 'vue'

import {
  listarEquipamentos,
  cadastrarEquipamento,
  atualizarEquipamento,
  excluirEquipamento,
} from './services/equipamentoService'

import EquipamentoTable from './components/EquipamentoTable.vue'
import EquipamentoModal from './components/EquipamentoModal.vue'
import ExcluirModal from './components/ExcluirModal.vue'

const equipamentos = ref([])
const carregando = ref(true)
const erro = ref('')

const busca = ref('')
const filtroStatus = ref('')

const modalAberto = ref(false)
const equipamentoSelecionado = ref(null)
const salvando = ref(false)
const erroModal = ref('')

const modalExclusaoAberto = ref(false)
const equipamentoParaExcluir = ref(null)
const excluindo = ref(false)
const erroExclusao = ref('')

const equipamentosFiltrados = computed(() => {
  return equipamentos.value.filter((equipamento) => {
    const correspondeNome = equipamento.nome
      .toLowerCase()
      .includes(busca.value.toLowerCase().trim())

    const correspondeStatus =
      filtroStatus.value === '' ||
      equipamento.status === filtroStatus.value

    return correspondeNome && correspondeStatus
  })
})

function limparFiltros() {
  busca.value = ''
  filtroStatus.value = ''
}

async function carregarEquipamentos() {
  carregando.value = true
  erro.value = ''

  try {
    equipamentos.value = await listarEquipamentos()
  } catch (error) {
    erro.value = error.message
  } finally {
    carregando.value = false
  }
}

function abrirCadastro() {
  equipamentoSelecionado.value = null
  erroModal.value = ''
  modalAberto.value = true
}

function abrirEdicao(equipamento) {
  equipamentoSelecionado.value = equipamento
  erroModal.value = ''
  modalAberto.value = true
}

function fecharModal() {
  modalAberto.value = false
  equipamentoSelecionado.value = null
  erroModal.value = ''
}

async function salvarEquipamento(dados) {
  salvando.value = true
  erroModal.value = ''

  try {
    if (equipamentoSelecionado.value) {
      const atualizado = await atualizarEquipamento(
        equipamentoSelecionado.value.id,
        dados,
      )

      equipamentos.value = equipamentos.value.map((equipamento) =>
        equipamento.id === atualizado.id ? atualizado : equipamento,
      )
    } else {
      const novo = await cadastrarEquipamento(dados)

      equipamentos.value.push(novo)
    }

    fecharModal()
  } catch (error) {
    erroModal.value = error.message
  } finally {
    salvando.value = false
  }
}

function abrirExclusao(equipamento) {
  equipamentoParaExcluir.value = equipamento
  erroExclusao.value = ''
  modalExclusaoAberto.value = true
}

function fecharExclusao() {
  modalExclusaoAberto.value = false
  equipamentoParaExcluir.value = null
  erroExclusao.value = ''
}

async function confirmarExclusao() {
  excluindo.value = true
  erroExclusao.value = ''

  try {
    const id = equipamentoParaExcluir.value.id

    await excluirEquipamento(id)

    equipamentos.value = equipamentos.value.filter(
      (equipamento) => equipamento.id !== id,
    )

    fecharExclusao()
  } catch (error) {
    erroExclusao.value = error.message
  } finally {
    excluindo.value = false
  }
}

onMounted(carregarEquipamentos)
</script>

<template>
  <header class="header">
    <h1>Lode Manutenções</h1>
  </header>

  <main class="container">
    <div class="page-heading">
      <h2>Equipamentos</h2>

      <button
        class="btn btn-primary"
        :disabled="carregando || !!erro"
        @click="abrirCadastro"
      >
        + Novo equipamento
      </button>
    </div>

    <div class="filters">
      <div class="search">
        <label for="busca">Buscar equipamento</label>

        <input
          id="busca"
          v-model="busca"
          placeholder="Digite o nome..."
        />
      </div>

      <div class="status-filter">
        <label for="status">Status</label>

        <select id="status" v-model="filtroStatus">
          <option value="">Todos os status</option>
          <option value="OPERACIONAL">Operacional</option>
          <option value="MANUTENCAO_NECESSARIA">
            Manutenção necessária
          </option>
          <option value="CRITICO">Crítico</option>
        </select>
      </div>

      <button class="btn" @click="limparFiltros">
        Limpar
      </button>
    </div>

    <p v-if="carregando">Carregando equipamentos...</p>

    <div v-else-if="erro">
      <p role="alert" class="error-message">{{ erro }}</p>
      <button class="btn" @click="carregarEquipamentos">Tentar novamente</button>
    </div>

    <EquipamentoTable
      v-else
      :equipamentos="equipamentosFiltrados"
      @editar="abrirEdicao"
      @excluir="abrirExclusao"
    />

    <p v-if="!carregando && !erro" class="total">
      Exibindo {{ equipamentosFiltrados.length }} de
      {{ equipamentos.length }} equipamentos
    </p>
  </main>

  <EquipamentoModal
    v-if="modalAberto"
    :equipamento="equipamentoSelecionado"
    :salvando="salvando"
    :erro="erroModal"
    @fechar="fecharModal"
    @salvar="salvarEquipamento"
  />

  <ExcluirModal
    v-if="modalExclusaoAberto"
    :equipamento="equipamentoParaExcluir"
    :excluindo="excluindo"
    :erro="erroExclusao"
    @fechar="fecharExclusao"
    @confirmar="confirmarExclusao"
  />
</template>
