import { Routes } from '@angular/router';
import { TabsPage } from './tabs.page';

export const routes: Routes = [
  {
    path: 'tabs',
    component: TabsPage,
    children: [
      {
        path: 'tab1',
        loadComponent: () =>
          import('../tab1/tab1.page').then((m) => m.Tab1Page),
      },
      {
        path: 'tab2',
        loadComponent: () =>
          import('../tab2/tab2.page').then((m) => m.Tab2Page),
      },
      {
        path: 'quiz',
        loadComponent: () =>
          import('../quiz/quiz.page').then((m) => m.QuizPage),
      },
      {
        path: 'quiz/details/:id',
        loadComponent: () =>
          import('../quiz/details/details.page').then((m) => m.DetailsPage),
      },
      {
        path: '',
        redirectTo: '/tabs/tab1',
        pathMatch: 'full',
      },
    ],
  },
  {
    path: '',
    redirectTo: '/tabs/tab1',
    pathMatch: 'full',
  },
  // {
  //   path: 'details/:id',
  //   loadComponent: () =>
  //     import('../quiz/details/details.page').then((m) => m.DetailsPage),
  // },
];
