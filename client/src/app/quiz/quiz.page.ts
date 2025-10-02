import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { IonHeader, IonToolbar, IonTitle, IonContent, IonList, IonItem, IonLabel, IonFab, IonFabButton, IonListHeader, IonIcon, ModalController } from '@ionic/angular/standalone';

import { ProjectModalComponent } from './project-modal/project-modal.component';
import { addIcons } from 'ionicons';
import { add, alertCircleOutline } from 'ionicons/icons';

import { QuizService } from "src/services/quiz.service";
import { ActivatedRoute, Router } from '@angular/router';


@Component({
  selector: 'learnix-quiz',
  templateUrl: 'quiz.page.html',
  styleUrls: ['quiz.page.scss'],
  imports: [CommonModule, IonHeader, IonToolbar, IonTitle, IonContent, IonList, IonItem, IonLabel, IonFab, IonFabButton, IonListHeader, IonIcon],
})
export class QuizPage {


  public myQuizzes: any = [];

  constructor(private modalCtrl: ModalController, private quizService: QuizService, private router: Router, private route: ActivatedRoute) {
    addIcons({ add, alertCircleOutline });

    this.loadData();
  }

  private loadData() {
    this.quizService.getAllQuizzes().subscribe({
      next: (data) => {
        this.myQuizzes = data
        console.log(data);
      },
      error: () => {

      }
    })
  }

  async openModal() {
    const modal = await this.modalCtrl.create({
      component: ProjectModalComponent,
      mode: "ios"
    });
    modal.present();

    const { data, role } = await modal.onWillDismiss();

    if (role === 'confirm') {
      this.loadData();
    }
  }

  goToQuizDetail(id: string) {
    this.router.navigate(['details', id], { relativeTo: this.route });
  }
  // , { relativeTo: this.route }
}
