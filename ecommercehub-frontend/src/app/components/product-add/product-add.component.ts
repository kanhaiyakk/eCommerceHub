import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ProductService } from '../../services/product.service';
import { CategoryService } from '../../services/category.service';
import { CategoryDTO } from '../../models/category.models';
import { ProductDTO } from '../../models/product.models';

@Component({
  selector: 'app-product-add',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './product-add.component.html',
  styleUrls: ['./product-add.component.css']
})
export class ProductAddComponent implements OnInit {
  product: ProductDTO = {
    id: 0,
    name: '',
    description: '',
    price: 0,
    stockQuantity: 0,
    active: true,
    imageUrl: '',
    categoryId: 0,
    categoryName: ''
  };

  categories: CategoryDTO[] = [];
  selectedFile: File | null = null;
  previewUrl: string | null = null;
  message = '';
  isError = false;

  constructor(
    private productService: ProductService,
    private categoryService: CategoryService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.categoryService.getAllCategories().subscribe({
      next: (data) => {
        this.categories = data;
        if (this.categories.length > 0) {
          this.product.categoryId = this.categories[0].id;
        }
      },
      error: (err) => console.error(err)
    });
  }

  onFileSelected(event: any): void {
    this.selectedFile = event.target.files[0];
    if (this.selectedFile) {
      const reader = new FileReader();
      reader.onload = (e: any) => {
        this.previewUrl = e.target.result;
      };
      reader.readAsDataURL(this.selectedFile);
    }
  }

  onSubmit(): void {
    if (this.selectedFile) {
      this.productService.uploadImage(this.selectedFile).subscribe({
        next: (res) => {
          this.product.imageUrl = res.fileUrl;
          this.saveProduct();
        },
        error: (err) => {
          this.message = 'Image upload failed!';
          this.isError = true;
          console.error(err);
        }
      });
    } else {
      this.saveProduct();
    }
  }

  saveProduct(): void {
    this.productService.createProduct(this.product).subscribe({
      next: () => {
        this.message = 'Product added successfully!';
        this.isError = false;
        setTimeout(() => this.router.navigate(['/']), 2000);
      },
      error: (err) => {
        this.message = 'Failed to add product!';
        this.isError = true;
        console.error(err);
      }
    });
  }
}
