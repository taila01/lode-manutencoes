<script setup>
defineProps({
  equipamentos: {
    type: Array,
    required: true,
  },
})

const emit = defineEmits(['editar', 'excluir'])

const statusLabels = {
  OPERACIONAL: 'Operacional',
  MANUTENCAO_NECESSARIA: 'Manutenção necessária',
  CRITICO: 'Crítico',
}

function formatarData(data) {
  return data.split('-').reverse().join('/')
}
</script>

<template>
  <div class="table-container">
    <table>
      <thead>
        <tr>
          <th>Nome</th>
          <th>Tipo</th>
          <th>Data de instalação</th>
          <th>Status</th>
          <th>Ações</th>
        </tr>
      </thead>

      <tbody>
        <tr v-for="equipamento in equipamentos" :key="equipamento.id">
          <td>{{ equipamento.nome }}</td>
          <td>{{ equipamento.tipo }}</td>
          <td>{{ formatarData(equipamento.dataInstalacao) }}</td>

          <td>
            <span :class="equipamento.status.toLowerCase()">
              {{ statusLabels[equipamento.status] }}
            </span>
          </td>

          <td>
            <div class="table-actions">
              <button
                class="btn btn-edit"
                @click="emit('editar', equipamento)"
              >
                Editar
              </button>

              <button
                class="btn btn-delete"
                @click="emit('excluir', equipamento)"
              >
                Excluir
              </button>
            </div>
          </td>
        </tr>

        <tr v-if="equipamentos.length === 0">
          <td colspan="5" class="empty-message">
            Nenhum equipamento encontrado.
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>
