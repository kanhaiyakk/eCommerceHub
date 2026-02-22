import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProductService } from '../../services/product.service';
import { CategoryService } from '../../services/category.service';
import { ProductDTO } from '../../models/product.models';
import { CategoryDTO } from '../../models/category.models';
import { RouterLink, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-product-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './product-list.component.html',
  styleUrl: './product-list.component.css'
})
export class ProductListComponent implements OnInit {
  products: ProductDTO[] = [];
  categories: CategoryDTO[] = [];
  pageNo = 0;
  pageSize = 12;
  totalElements = 0;
  currentCategoryId?: number;
  searchKeyword?: string;

  constructor(
    private productService: ProductService,
    private categoryService: CategoryService,
    private route: ActivatedRoute
  ) { }

  ngOnInit(): void {
    this.loadCategories();
    this.route.queryParams.subscribe(params => {
      this.currentCategoryId = params['categoryId'];
      this.searchKeyword = params['keyword'];
      this.loadProducts();
    });
  }

  loadCategories(): void {
    this.categoryService.getAllCategories().subscribe({
      next: data => {
        this.categories = data;
      },
      error: err => console.error(err)
    });
  }

  loadProducts(): void {
    this.productService.getAllProducts({
      pageNo: this.pageNo,
      pageSize: this.pageSize,
      categoryId: this.currentCategoryId,
      keyword: this.searchKeyword
    }).subscribe({
      next: data => {
        this.products = data.content;
        this.totalElements = data.totalElements;
      },
      error: err => console.error(err)
    });
  }

  filterByCategory(categoryId?: number): void {
    this.currentCategoryId = categoryId;
    this.pageNo = 0;
    this.loadProducts();
  }
}
