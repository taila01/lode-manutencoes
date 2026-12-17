const API_URL = '/api/equipamentos'

async function requisitar(url, opcoes) {
  let resposta

  try {
    resposta = await fetch(url, opcoes)
  } catch {
    throw new Error('Não foi possível conectar ao servidor. Verifique a conexão e tente novamente.')
  }

  if (resposta.status === 400) {
    throw new Error('Verifique os dados informados e tente novamente.')
  }
  if (resposta.status === 404) {
    throw new Error('Equipamento não encontrado. Atualize a página e tente novamente.')
  }
  if (!resposta.ok) {
    throw new Error(`Erro do servidor (HTTP ${resposta.status}). Tente novamente mais tarde.`)
  }

  if (resposta.status !== 204) {
    return resposta.json()
  }
}

export function listarEquipamentos() {
  return requisitar(API_URL)
}

export function cadastrarEquipamento(equipamento) {
  return requisitar(API_URL, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(equipamento),
  })
}

export function atualizarEquipamento(id, equipamento) {
  return requisitar(`${API_URL}/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(equipamento),
  })
}

export function excluirEquipamento(id) {
  return requisitar(`${API_URL}/${id}`, { method: 'DELETE' })
}
