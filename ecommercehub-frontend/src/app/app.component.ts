import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterOutlet, RouterLink, Router } from '@angular/router';
import { StorageService } from './services/storage.service';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterOutlet, RouterLink, FormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  isLoggedIn = false;
  isAdmin = false;
  email?: string;
  searchKeyword: string = '';

  constructor(
    private storageService: StorageService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.isLoggedIn = this.storageService.isLoggedIn();

    if (this.isLoggedIn) {
      const user = this.storageService.getUser();
      this.email = user.email;
      this.isAdmin = user.roles && user.roles.includes('ROLE_ADMIN');
    }
  }

  doSearch(): void {
    this.router.navigate(['/home'], { queryParams: { keyword: this.searchKeyword } });
  }

  logout(): void {
    this.storageService.clean();
    window.location.reload();
  }
}
