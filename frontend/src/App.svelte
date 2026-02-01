<script>
  import { onMount } from 'svelte';
  let products = [];
  let error = null;
  const catalogUrl = 'http://localhost:8080/saas/catalog';

  async function fetchProducts() {
    try {
      const response = await fetch(catalogUrl, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          'X-API-KEY': 'my-secret-api-key-12345',
          'X-TENANT-ID': 'shop-123'
        }
      });
      if (!response.ok) {
        throw new Error(`Error fetching products: ${response.statusText}`);
      }
      products = await response.json();
    } catch (err) {
      error = err.message;
    }
  }

  onMount(() => {
    fetchProducts();
  });
</script>

<main>
  <h1>Product Catalog</h1>
  {#if error}
    <p class="error">{error}</p>
  {:else if products.length === 0}
    <p>Loading products...</p>
  {:else}
    <ul>
      {#each products as product}
        <li>
          <p><strong>{product.name}</strong></p>
          <p>Price: {product.price} €</p>
          <p>Size: {product.size}</p>
          <p>Color: {product.color}</p>
        </li>
      {/each}
    </ul>
  {/if}
</main>

<style>
  main {
    padding: 50px;
  }
  .error {
    color: red;
  }
  ul {
    list-style: none;
    padding: 0;
  }
  li {
    border: 1px solid #ccc;
    margin: 10px 0;
    padding: 10px;
  }
</style>
